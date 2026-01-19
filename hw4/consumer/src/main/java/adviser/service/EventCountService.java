package adviser.service;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.*;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class EventCountService {

    @Bean
    public KStream<String, String> kStream(StreamsBuilder streamsBuilder) {

        KStream<String, String> stream = streamsBuilder.stream(
                "events", Consumed.with(Serdes.String(), Serdes.String())
        );

        stream.groupByKey()
                .windowedBy(SessionWindows.with(Duration.ofMinutes(5)))
                .count(Materialized.as("events-count-store"))
                .toStream()
                .foreach((windowedKey, count) -> {
                    System.out.println(
                            "Key: " + windowedKey.key() +
                            ", Window: [" + windowedKey.window().startTime() +
                            " - " + windowedKey.window().endTime() +
                            "], Count: " + count
                    );
                });

        return stream;
    }

}
