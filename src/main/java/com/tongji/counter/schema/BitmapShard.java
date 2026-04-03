package com.tongji.counter.schema;

/**
 * 位图分片策略：采用固定分片大小避免单键膨胀，提升并发性能。
 */
public final class BitmapShard {
    private BitmapShard() {}

    public static final int CHUNK_SIZE = 32768; // 32K bits = 4KB per shard

    /**
     * 根据用户ID计算所属分片索引。
     */
    public static long chunkOf(long userId) {
        return userId / CHUNK_SIZE;
    }

    /**
     * 计算用户ID在分片内的位偏移。
     */
    public static long bitOf(long userId) {
        return userId % CHUNK_SIZE;
    }
}