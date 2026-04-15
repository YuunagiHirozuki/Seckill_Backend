Write-Host "Auto Reset&Test"

$scriptDir = $PSScriptRoot

Write-Host "`n[1] Reset MQ"

docker exec rabbitmq rabbitmqctl purge_queue seckill.queue

if ($LASTEXITCODE -eq 0) {
    Write-Host "MQ reset OK"
} else {
    Write-Host "MQ reset FAILED"
    exit 1
}

Write-Host "`n[2] Reset MySQL"

Get-Content "$scriptDir\base\mysql-reset.sql" | mariadb -u root -p123456 seckill

if ($LASTEXITCODE -eq 0) {
    Write-Host "MySQL reset OK"
} else {
    Write-Host "MySQL reset FAILED"
    exit 1
}

Write-Host "`n[3] Reset Redis"
Write-Host "Reload Redis from MySQL"
$stock = mariadb -u root -p123456 -N -e "SELECT stock FROM items WHERE id=1" seckill
$limit = mariadb -u root -p123456 -N -e "SELECT quantity_limit FROM items WHERE id=1" seckill

$stock = $stock.Trim()
$limit = $limit.Trim()

# 清空 Redis
docker exec redis redis-cli FLUSHDB


# 重建缓存
docker exec redis redis-cli SET seckill:stock:1 "$stock"
docker exec redis redis-cli SET seckill:quantity_limit:1 "$limit"

if ($LASTEXITCODE -eq 0) {
    Write-Host "Redis reset OK"
} else {
    Write-Host "Redis reset FAILED"
    exit 1
}

Start-Sleep -Seconds 3

Write-Host "`n[4] Start Testing"
Start-Process "http://127.0.0.1:5665"
$env:K6_WEB_DASHBOARD="true"; k6 run $scriptDir\base\buy-test.js


