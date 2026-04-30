#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(NULL);

    int n;
    long long t;
    cin >> n >> t;

    vector<long long> k(n);
    long long minTime = LLONG_MAX;

    for (int i = 0; i < n; i++) {
        cin >> k[i];
        minTime = min(minTime, k[i]);
    }

    long long low = 1;
    long long high = minTime * t;
    long long ans = high;

    while (low <= high) {
        long long mid = low + (high - low) / 2;

        long long total = 0;
        for (int i = 0; i < n; i++) {
            total += mid / k[i];
            if (total >= t) break; // prevent overflow
        }

        if (total >= t) {
            ans = mid;
            high = mid - 1; // try smaller time
        } else {
            low = mid + 1; // need more time
        }
    }

    cout << ans << "\n";
    return 0;
}