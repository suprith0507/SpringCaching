package com.example.SpringSecurity.configs;

//import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.boot.cache.autoconfigure.CacheProperties;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
//import org.springframework.cache.caffeine.CaffeineCacheManager;
//import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
//import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.cache.concurrent.ConcurrentMapCache;
import org.springframework.cache.support.CompositeCacheManager;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.*;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.List;

@Configuration
@EnableCaching
public class CacheConfig {

//    @Bean
//    public CacheManager cacheManager() {
//        ConcurrentMapCacheManager cacheManager = new ConcurrentMapCacheManager();
//        return cacheManager;
//        //this is used for inmemory caching.cant scaleup;cant attach to loadbalancer based apps and is not distributed in nature.
//        //this cant support TTL and TTI
//        //if you want TTL and TTL with inmemory use caffeine.
//        //if you want TTL and TTI with server use redis local
//        //if you want TTL TTL and central server independent cache use redis cloud
//        //if you want mix and match of both use simple cache manager(one cache one name and unique. list of unique caches)(cache can be local or vendorbased)
          //if you want to implement same cache in 2 different types(local and vendorcache) use compositecachemanager
//        // this will get returned by default even though you don't add anything explicitly and use @cacheable on any method.
//    }

    /*@Bean
    public CacheManager cacheManager2() {
        //if you want TTL and TTL with inmemory use caffeine.
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        cacheManager.setCaffeine(Caffeine.newBuilder().maximumSize(1000).expireAfterAccess(Duration.ofMinutes(1)).expireAfterWrite(Duration.ofMinutes(1)));
        return cacheManager;
    }*/
  /*  @Bean
    public CacheManager cacheManager(RedisConnectionFactory redisConnectionFactory) {
        //if you want TTL and TTI with server use redis local
//        //if you want TTL TTL and central server independent cache use redis cloud
        RedisSerializer<Object> serializer = RedisSerializer.json();
        RedisCacheConfiguration config = RedisCacheConfiguration.
                defaultCacheConfig().
                entryTtl(Duration.ofSeconds(30)).
                enableTimeToIdle().
                serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer())).
                serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(serializer));
        return RedisCacheManager.builder(redisConnectionFactory).cacheDefaults(config).build();
    }*/
    /*@Bean
    public CacheManager cacheManager(RedisConnectionFactory redisConnectionFactory) {
    //if you want mix and match of both use simple cache manager(one cache one name and unique. list of unique caches)(cache can be local or vendorbased)
        SimpleCacheManager simpleCacheManager = new SimpleCacheManager();
        CaffeineCache customerCache =
                new CaffeineCache(
                        "CustomersCache",
                        Caffeine.newBuilder()
                                .maximumSize(1000)
                                .expireAfterWrite(
                                        Duration.ofMinutes(5))
                                .build()
                );
        ConcurrentMapCache productCache = new ConcurrentMapCache("ProductsCache");
        simpleCacheManager.setCaches(List.of(customerCache, productCache));
        return simpleCacheManager;
    }*/


  /*  @Bean
    public CacheManager cacheManager5(RedisConnectionFactory redisConnectionFactory) {
//if you want to implement same cache in 2 different types(local and vendorcache) use compositecachemanager
        CaffeineCacheManager caffeineCacheManager=new CaffeineCacheManager();

        caffeineCacheManager.setCaffeine(
                CacheProperties.Caffeine.newBuilder()
                        .maximumSize(1000)
                        .expireAfterAccess(Duration.ofMinutes(1))
                        .expireAfterWrite(Duration.ofMinutes(5))
        );

        RedisCacheConfiguration redisConfig=
                RedisCacheConfiguration.defaultCacheConfig()
                        .entryTtl(Duration.ofMinutes(30))
                        .enableTimeToIdle()
                        .serializeKeysWith(
                                RedisSerializationContext.SerializationPair.fromSerializer(
                                        RedisSerializer.string()
                                )
                        )
                        .serializeValuesWith(
                                RedisSerializationContext.SerializationPair.fromSerializer(
                                        RedisSerializer.json()
                                )
                        );

        RedisCacheManager redisCacheManager=
                RedisCacheManager.builder(redisConnectionFactory)
                        .cacheDefaults(redisConfig)
                        .build();

        CompositeCacheManager compositeCacheManager=
                new CompositeCacheManager(
                        caffeineCacheManager,
                        redisCacheManager
                );

        compositeCacheManager.setFallbackToNoOpCache(false);

        return compositeCacheManager;
    }
*/
}
