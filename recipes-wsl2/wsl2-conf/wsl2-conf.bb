SUMMARY = "WSL2 settings: start systemd, log in as root, find the WSL GPU libraries"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://wsl.conf \
    file://wsl2-gpu.sh \
"

S = "${UNPACKDIR}"

inherit allarch

do_install() {
    install -d ${D}${sysconfdir}/profile.d ${D}${sysconfdir}/ld.so.conf.d
    install -m 0644 ${S}/wsl.conf ${D}${sysconfdir}/wsl.conf
    install -m 0644 ${S}/wsl2-gpu.sh ${D}${sysconfdir}/profile.d/wsl2-gpu.sh
}

FILES:${PN} = "${sysconfdir}"
