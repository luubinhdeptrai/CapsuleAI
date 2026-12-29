package com.capsuleai.personalcontext.application;

import com.capsuleai.personalcontext.domain.PreferenceValueProblem;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Offline curated location geocoding index with case- and diacritic-insensitive substring matching.
 */
public final class SearchLocationsService {

    public static final int DEFAULT_LIMIT = 5;
    public static final int MIN_LIMIT = 1;
    public static final int MAX_LIMIT = 10;

    private static final Pattern COMBINING_MARKS = Pattern.compile("\\p{M}+");
    private static final Pattern WHITESPACE = Pattern.compile("\\s+");

    private record Entry(LocationCandidate candidate, String normalizedCity, String normalizedLabel,
                         String normalizedCountry, List<String> normalizedAliases, int order) {
    }

    private static final List<Entry> INDEX = buildIndex();

    public List<LocationCandidate> search(String query, int limit) {
        if (limit < MIN_LIMIT || limit > MAX_LIMIT) {
            throw new LocationValidationException(
                    List.of(new PreferenceFieldViolation("limit", PreferenceValueProblem.UNSUPPORTED_VALUE)));
        }
        if (query == null) {
            return List.of();
        }
        String needle = normalize(query);
        if (needle.isEmpty()) {
            return List.of();
        }

        record Scored(LocationCandidate candidate, int rank, int order) {
        }

        List<Scored> matches = new ArrayList<>();
        for (Entry entry : INDEX) {
            int rank = score(entry, needle);
            if (rank >= 0) {
                matches.add(new Scored(entry.candidate(), rank, entry.order()));
            }
        }
        matches.sort(Comparator.comparingInt(Scored::rank).thenComparingInt(Scored::order));
        int count = Math.min(limit, matches.size());
        List<LocationCandidate> results = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            results.add(matches.get(i).candidate());
        }
        return List.copyOf(results);
    }

    private static int score(Entry entry, String needle) {
        if (entry.normalizedCity().equals(needle)) {
            return 0;
        }
        if (entry.normalizedCity().startsWith(needle)) {
            return 1;
        }
        for (String alias : entry.normalizedAliases()) {
            if (alias.equals(needle)) {
                return 1;
            }
            if (alias.startsWith(needle)) {
                return 2;
            }
        }
        if (entry.normalizedLabel().startsWith(needle)) {
            return 2;
        }
        if (entry.normalizedCity().contains(needle)) {
            return 3;
        }
        for (String alias : entry.normalizedAliases()) {
            if (alias.contains(needle)) {
                return 4;
            }
        }
        if (entry.normalizedLabel().contains(needle)) {
            return 4;
        }
        if (entry.normalizedCountry().contains(needle)) {
            return 5;
        }
        return -1;
    }

    static String normalize(String raw) {
        String decomposed = Normalizer.normalize(raw, Normalizer.Form.NFD);
        String withoutMarks = COMBINING_MARKS.matcher(decomposed).replaceAll("");
        String folded = withoutMarks.replace('đ', 'd').replace('Đ', 'D').toLowerCase(Locale.ROOT);
        return WHITESPACE.matcher(folded.trim()).replaceAll(" ");
    }

    private static List<Entry> buildIndex() {
        List<Entry> entries = new ArrayList<>();
        // Vietnamese cities
        add(entries, "Ho Chi Minh City", "Vietnam", 10.8231, 106.6297,
                "HCMC", "Saigon", "Sài Gòn", "TP.HCM", "TP HCM", "TPHCM", "Ho Chi Minh", "Hồ Chí Minh");
        add(entries, "Hanoi", "Vietnam", 21.0285, 105.8542, "Hà Nội", "Ha Noi", "HN");
        add(entries, "Da Nang", "Vietnam", 16.0544, 108.2022, "Đà Nẵng", "Danang", "DN");
        add(entries, "Hue", "Vietnam", 16.4637, 107.5909, "Huế", "Thua Thien Hue");
        add(entries, "Can Tho", "Vietnam", 10.0452, 105.7469, "Cần Thơ");
        add(entries, "Hai Phong", "Vietnam", 20.8449, 106.6881, "Hải Phòng", "Haiphong");
        add(entries, "Nha Trang", "Vietnam", 12.2388, 109.1967, "Khanh Hoa");
        add(entries, "Da Lat", "Vietnam", 11.9404, 108.4583, "Đà Lạt", "Dalat", "Lam Dong");
        add(entries, "Vung Tau", "Vietnam", 10.3460, 107.0843, "Vũng Tàu", "Ba Ria Vung Tau");
        add(entries, "Bien Hoa", "Vietnam", 10.9574, 106.8427, "Biên Hòa", "Dong Nai");
        add(entries, "Quy Nhon", "Vietnam", 13.7830, 109.2197, "Quy Nhơn", "Binh Dinh");
        add(entries, "Buon Ma Thuot", "Vietnam", 12.6667, 108.0500, "Buôn Ma Thuột", "Dak Lak");
        add(entries, "Phu Quoc", "Vietnam", 10.2899, 103.9840, "Phú Quốc", "Kien Giang");
        add(entries, "Hoi An", "Vietnam", 15.8801, 108.3380, "Hội An", "Quang Nam");
        add(entries, "Phan Thiet", "Vietnam", 10.9289, 108.1021, "Phan Thiết", "Binh Thuan");
        // Major global cities
        add(entries, "Lisbon", "Portugal", 38.7223, -9.1393, "Lisboa");
        add(entries, "Porto", "Portugal", 41.1579, -8.6291);
        add(entries, "London", "United Kingdom", 51.5072, -0.1276, "UK");
        add(entries, "Paris", "France", 48.8566, 2.3522);
        add(entries, "Tokyo", "Japan", 35.6762, 139.6503);
        add(entries, "Osaka", "Japan", 34.6937, 135.5023);
        add(entries, "Kyoto", "Japan", 35.0116, 135.7681);
        add(entries, "Seoul", "South Korea", 37.5665, 126.9780, "Korea");
        add(entries, "Busan", "South Korea", 35.1796, 129.0756);
        add(entries, "New York", "United States", 40.7128, -74.0060, "NYC", "New York City", "USA");
        add(entries, "San Francisco", "United States", 37.7749, -122.4194, "SF");
        add(entries, "Los Angeles", "United States", 34.0522, -118.2437, "LA");
        add(entries, "Chicago", "United States", 41.8781, -87.6298);
        add(entries, "Seattle", "United States", 47.6062, -122.3321);
        add(entries, "Toronto", "Canada", 43.6532, -79.3832);
        add(entries, "Vancouver", "Canada", 49.2827, -123.1207);
        add(entries, "Singapore", "Singapore", 1.3521, 103.8198, "SG");
        add(entries, "Bangkok", "Thailand", 13.7563, 100.5018, "BKK");
        add(entries, "Chiang Mai", "Thailand", 18.7883, 98.9853);
        add(entries, "Sydney", "Australia", -33.8688, 151.2093);
        add(entries, "Melbourne", "Australia", -37.8136, 144.9631);
        add(entries, "Auckland", "New Zealand", -36.8485, 174.7633);
        add(entries, "Berlin", "Germany", 52.5200, 13.4050);
        add(entries, "Munich", "Germany", 48.1351, 11.5820, "München");
        add(entries, "Amsterdam", "Netherlands", 52.3676, 4.9041);
        add(entries, "Madrid", "Spain", 40.4168, -3.7038);
        add(entries, "Barcelona", "Spain", 41.3874, 2.1686);
        add(entries, "Rome", "Italy", 41.9028, 12.4964, "Roma");
        add(entries, "Milan", "Italy", 45.4642, 9.1900, "Milano");
        add(entries, "Vienna", "Austria", 48.2082, 16.3738, "Wien");
        add(entries, "Prague", "Czech Republic", 50.0755, 14.4378, "Praha");
        add(entries, "Zurich", "Switzerland", 47.3769, 8.5417, "Zürich");
        add(entries, "Taipei", "Taiwan", 25.0330, 121.5654);
        add(entries, "Hong Kong", "Hong Kong", 22.3193, 114.1694, "HK");
        add(entries, "Shanghai", "China", 31.2304, 121.4737);
        add(entries, "Beijing", "China", 39.9042, 116.4074);
        add(entries, "Shenzhen", "China", 22.5431, 114.0579);
        add(entries, "Kuala Lumpur", "Malaysia", 3.1390, 101.6869, "KL");
        add(entries, "Jakarta", "Indonesia", -6.2088, 106.8456);
        add(entries, "Denpasar", "Indonesia", -8.6705, 115.2126, "Bali");
        add(entries, "Manila", "Philippines", 14.5995, 120.9842);
        add(entries, "Dubai", "United Arab Emirates", 25.2048, 55.2708, "UAE");
        return List.copyOf(entries);
    }

    private static void add(List<Entry> entries, String city, String country, double latitude, double longitude,
                            String... aliases) {
        String label = city + ", " + country;
        List<String> normalizedAliases = new ArrayList<>(aliases.length);
        for (String alias : aliases) {
            normalizedAliases.add(normalize(alias));
        }
        entries.add(new Entry(
                new LocationCandidate(label, city, country, latitude, longitude),
                normalize(city),
                normalize(label),
                normalize(country),
                List.copyOf(normalizedAliases),
                entries.size()));
    }
}
