# Package group for Rockchip hardware multimedia acceleration

SUMMARY = "Rockchip multimedia hardware acceleration packages"
DESCRIPTION = "Package group containing Rockchip MPP, RGA and related \
multimedia acceleration libraries for video encode/decode and 2D graphics"

# The Radxa machine override adds media transport plugins to this group.
PACKAGE_ARCH = "${MACHINE_ARCH}"
inherit packagegroup

# Note that it may be possible that we could use rockchip-drm instead of linux-rockchip
RDEPENDS:${PN} = " \
    rockchip-mpp \
    rockchip-librga \
    rockchip-gstreamer \
    gstreamer1.0 \
    gstreamer1.0-plugins-base-meta \
    gstreamer1.0-plugins-good-meta \
    gstreamer1.0-plugins-bad-meta \
"

# Keep these pipeline elements explicit, even if the meta packages change.
RDEPENDS:${PN}:append:radxa-zero3w = " \
    gstreamer1.0-plugins-bad-videoparsersbad \
    gstreamer1.0-plugins-bad-kms \
    gstreamer1.0-plugins-bad-webrtc \
    gstreamer1.0-plugins-bad-dtls \
    gstreamer1.0-plugins-bad-srtp \
    gstreamer1.0-plugins-bad-sctp \
    gstreamer1.0-plugins-base-opus \
    gstreamer1.0-plugins-good-rtp \
    gstreamer1.0-plugins-good-rtpmanager \
    libnice \
"
