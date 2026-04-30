package com.demo.uuiddemo;

import com.github.f4b6a3.uuid.UuidCreator;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit test demonstrating UUID v7 chronological ordering.
 * Does NOT require a running database — pure logic test.
 */
class UuidV7OrderingTest {

    @Test
    void uuidV7ShouldBeChronologicallyOrdered() throws InterruptedException {
        List<UUID> uuids = new ArrayList<>();

        // Generate UUIDs with small delays to ensure different timestamps
        for (int i = 0; i < 5; i++) {
            uuids.add(UuidCreator.getTimeOrderedEpoch());
            Thread.sleep(5); // 5ms apart
        }

        // UUID v7 compareTo() reflects time order because timestamp is in high bits
        for (int i = 1; i < uuids.size(); i++) {
            assertThat(uuids.get(i)).isGreaterThan(uuids.get(i - 1));
        }

        System.out.println("Generated UUIDs in order:");
        uuids.forEach(u -> System.out.println("  " + u));
    }

    @Test
    void uuidV7StringComparisonShouldAlsoBeChronological() throws InterruptedException {
        List<String> uuidStrings = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            uuidStrings.add(UuidCreator.getTimeOrderedEpoch().toString());
            Thread.sleep(5);
        }

        // String comparison also works because UUID v7 is lexicographically sortable
        for (int i = 1; i < uuidStrings.size(); i++) {
            assertThat(uuidStrings.get(i)).isGreaterThan(uuidStrings.get(i - 1));
        }
    }
}
