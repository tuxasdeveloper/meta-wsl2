# Root file system fixes for running the image as a WSL2 distro

ROOTFS_POSTPROCESS_COMMAND:append = " wsl2_rootfs_fixup"

wsl2_rootfs_fixup() {
    # WSL writes /etc/resolv.conf itself when the distro starts. A link to
    # connman's file would stay dangling, because connman leaves eth0 to WSL.
    if [ -L ${IMAGE_ROOTFS}${sysconfdir}/resolv.conf ]; then
        rm -f ${IMAGE_ROOTFS}${sysconfdir}/resolv.conf
    fi
}
