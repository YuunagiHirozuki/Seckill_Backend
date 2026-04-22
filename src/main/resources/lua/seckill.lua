-- KEYS[1] = stock
-- KEYS[2] = user buy record

-- ARGV[1] = userId
-- ARGV[2] = limit
-- ARGV[3] = quantity

local stock = tonumber(redis.call("GET", KEYS[1]))
local userId = ARGV[1]
local limit = tonumber(ARGV[2])
local quantity = tonumber(ARGV[3])

-- 库存判断

if not stock or stock < quantity then
    return 0
end

local count = tonumber(redis.call("HGET", KEYS[2], userId) or "0")

-- 限购判断
if count + quantity > limit then
    return 2
end

-- 扣库存
redis.call("DECRBY", KEYS[1], quantity)

-- 用户购买次数累加
redis.call("HINCRBY", KEYS[2], userId, quantity)

return 1