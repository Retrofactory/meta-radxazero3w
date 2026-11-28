# Appends to core-image-arcadia.bb do not apply to the development recipe
# that includes it. Keep the Rockchip media stack available on Radxa dev images.
# iperf3 is a development-only accessory for radio throughput checks.
IMAGE_INSTALL:append:radxa-zero3w = " packagegroup-rockchip-multimedia iperf3"
