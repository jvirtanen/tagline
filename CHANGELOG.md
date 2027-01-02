# Release Notes

## 0.3.0 (????-??-??)

- Optimize Float decoding. The benchmark results on Apple MacBook Pro (M1 Pro,
  2021) indicate 46% reduction in operation latency when decoding the maximum
  number of digits, with the rest of the value range remaining essentially the
  same.

- Optimize Int decoding. The benchmark results on Apple MacBook Pro (M1 Pro,
  2021) indicate 52% reduction in operation latency when decoding the maximum
  number of digits, with the rest of the value range remaining essentially the
  same.

- Fix `FixValue#asTimestamp()` to allow concurrent reads by different threads.

- Fix `FixValue#asFloat()` to allow concurrent reads by different threads.

- Fix `PooledFixFieldList#deallocate()`. Instead of resetting the reference
  count when returning an instance to the pool, reset it when taking one out.
  This avoids a potential race condition and maintains the correct reference
  count of zero while in the pool.

## 0.2.0 (2026-09-09)

- Fix Coordinated Omission (CO) in Tagline Initiator by recording the intended
  send time rather than the actual send time. The actual send time lags the
  intended send time when the event loop is busy processing previous messages
  at the intended send time.

- Fix `FixCheckSumCalculator#calculate(ByteBuf)`, which currently fails if the
  reader index is anything but zero.

- Optimize `FixDate`, `FixTime`, and `FixTimestamp` encoding. The benchmark
  results on Apple MacBook Pro (M1 Pro, 2021) indicate 32–51% reduction in
  operation latency with `FixTimestamp` encoding benefiting the most: before
  the changes it took 12.27 ns/op, after the changes just under half of that.

- Optimize tag and BodyLength(9) encoding. The benchmark results on Apple
  MacBook Pro (M1 Pro, 2021) indicate an average of 4% reduction in the
  operation latency with larger integer values benefiting the most.

- Optimize `FixDate`, `FixTime`, and `FixTimestamp` decoding. The benchmark
  results on Apple MacBook Pro (M1 Pro, 2021) indicate 47–68% reduction in
  operation latency with `FixTimestamp` decoding benefiting the most: before
  the changes it took 14.51 ns/op, after the changes just 4.67 ns/op.

## 0.1.0 (2026-06-20)

- Initial release
