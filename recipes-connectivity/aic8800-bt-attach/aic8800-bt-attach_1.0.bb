SUMMARY = "Attach the Radxa Zero 3W AIC8800D80 Bluetooth controller on UART1"
DESCRIPTION = "udev rule and systemd unit that attach the AIC8800D80 \
Bluetooth controller on /dev/ttyS1 right after the AIC8800 Wi-Fi driver \
loads its combo firmware. Only enables the hardware; no pairing or \
Bluetooth configuration is installed."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://99-aic8800-bt-attach.rules \
    file://aic8800-bt-attach.service \
"
S = "${UNPACKDIR}"

COMPATIBLE_MACHINE = "radxa-zero3w"
PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit features_check
REQUIRED_DISTRO_FEATURES = "systemd"

do_install() {
    install -d ${D}${nonarch_base_libdir}/udev/rules.d
    install -m 0644 ${UNPACKDIR}/99-aic8800-bt-attach.rules ${D}${nonarch_base_libdir}/udev/rules.d/
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/aic8800-bt-attach.service ${D}${systemd_system_unitdir}/
}

FILES:${PN} = " \
    ${nonarch_base_libdir}/udev/rules.d/99-aic8800-bt-attach.rules \
    ${systemd_system_unitdir}/aic8800-bt-attach.service \
"

# hciattach comes from bluez5 (installed with its default "deprecated" config).
RDEPENDS:${PN} = "bluez5"
