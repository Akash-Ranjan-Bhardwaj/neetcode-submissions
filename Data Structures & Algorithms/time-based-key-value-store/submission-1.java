class Pair {
    int num;
    String s;

    Pair(int num, String s) {
        this.num = num;
        this.s = s;
    }
}

class TimeMap {
    HashMap<String, List<Pair>> map = new HashMap<>();

    public TimeMap() {}

    public void set(String key, String value, int timestamp) {
        if (map.containsKey(key)) {
            map.get(key).add(new Pair(timestamp, value));
        } else {
            map.put(key, new ArrayList<>(List.of(new Pair(timestamp, value))));
        }
        return;
    }

    private String bs(int target, String key, List<Pair> list) {
        int l = 0;
        int h = list.size() - 1;
        String ans = "";
        while (l <= h) {
            int mid = (l + h) / 2;

            if (list.get(mid).num <= target) {
                ans = list.get(mid).s;
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }

        return ans;
    }

    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
    return "";
}
        return bs(timestamp, key, map.get(key));
    }
}
