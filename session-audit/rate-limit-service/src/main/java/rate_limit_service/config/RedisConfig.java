package rate_limit_service.config;

import io.lettuce.core.ClientOptions;
import io.lettuce.core.SocketOptions;
import io.lettuce.core.api.StatefulConnection;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettucePoolingClientConfiguration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
public class RedisConfig {

    // Configuración del pool de conexiones
    public GenericObjectPoolConfig<StatefulConnection<?, ?>> getPoolConfig() {
        GenericObjectPoolConfig<StatefulConnection<?, ?>> poolConfig = new GenericObjectPoolConfig<>();
        poolConfig.setMaxTotal(50); // Maximo de conexiones en el pool
        poolConfig.setMaxIdle(10); // Maximo de Conexiones Inactivas.
        poolConfig.setMinIdle(5); // Minimo de conexiones Inactivas.
        return poolConfig;
    }

    /**
     * Bean que configura y crea la fábrica de conexiones a Redis.
     * Esta es la fuente de donde Spring Security y otros servicios obtienen sus conexiones.
     */

    @Bean
    public RedisConnectionFactory redisConnectionFactory() {
        // 1. Configuración del pool de conexiones
        LettucePoolingClientConfiguration poolingConfig = LettucePoolingClientConfiguration.builder()
                .poolConfig(getPoolConfig())  // Usa la configuración de límites definida arriba.
                .commandTimeout(Duration.ofSeconds(5)) // Límite de tiempo para esperar la respuesta de un comando Redis.
                .clientOptions(ClientOptions.builder()
                        .socketOptions(SocketOptions.builder()
                                .connectTimeout(Duration.ofSeconds(5))
                                .keepAlive(true) // Habilita la comprobación periódica de la conexión TCP (KeepAlive).
                                .build())
                        .build())
                .build();

        // 2. Configuración de la conexión a Redis (standalone)
        RedisStandaloneConfiguration configuration = new RedisStandaloneConfiguration();
        configuration.setHostName("localhost"); // ⚠️ "localhost"
        configuration.setPort(6379);

        // 3. Crear la fábrica de conexiones con Lettuce
        // Combina la configuración de la ubicación (configuration) con la configuración del pool (poolingConfig).
        return new LettuceConnectionFactory(configuration, poolingConfig);
    }

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(redisConnectionFactory);

        // Serializadores
        // Serializadores: Define cómo los objetos Java se convierten a bytes para almacenarse en Redis.

        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());

        // Hash Serializer: Para claves y valores dentro de estructuras de datos tipo Hash.
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());

        template.afterPropertiesSet();
        return template;
    }
}
