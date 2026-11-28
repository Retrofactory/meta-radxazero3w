# GStreamer Rockchip Hardware-Accelerated Plugins
# Provides MPP video encode/decode plugins for GStreamer

SUMMARY = "GStreamer plugins for Rockchip hardware acceleration"
DESCRIPTION = "GStreamer 1.0 plugins using Rockchip MPP for hardware-accelerated \
video encoding, decoding, and RGA for color space conversion"
HOMEPAGE = "https://github.com/JeffyCN/mirrors/tree/gstreamer-rockchip"
SECTION = "multimedia"
LICENSE = "LGPL-2.1-or-later"
LIC_FILES_CHKSUM = "file://COPYING;md5=4fbd65380cdd255951079008b364516c"

DEPENDS = " \
    gstreamer1.0 \
    gstreamer1.0-plugins-base \
    rockchip-mpp \
    rockchip-librga \
    libdrm \
"

SRCREV = "d33af1daedf36247782d57d6539bdd1162a1dd07"
SRC_URI = "git://github.com/JeffyCN/mirrors.git;protocol=https;branch=gstreamer-rockchip \
    file://0001-mppvideodec-negotiate-linear-nv12-dma-drm.patch \
"

# This mirror also contains unrelated histories, including the Linux kernel.
BB_GIT_SHALLOW = "1"
BB_GIT_SHALLOW_DEPTH = "1"


inherit meson pkgconfig

EXTRA_OEMESON = " \
    -Ddefault_library=shared \
"

# GStreamer plugins install to gstreamer-1.0 directory
FILES:${PN} += " \
    ${libdir}/gstreamer-1.0/*.so \
"

FILES:${PN}-dev += " \
    ${libdir}/gstreamer-1.0/*.a \
    ${libdir}/gstreamer-1.0/pkgconfig \
"

# Runtime dependencies
RDEPENDS:${PN} += " \
    gstreamer1.0 \
    gstreamer1.0-plugins-base \
    rockchip-mpp \
    rockchip-librga \
"

# Skip QA checks for GStreamer plugins (they're loaded dynamically)
INSANE_SKIP:${PN} += "dev-so"

COMPATIBLE_MACHINE = "(rk3566|rk3568|rk3588)"
