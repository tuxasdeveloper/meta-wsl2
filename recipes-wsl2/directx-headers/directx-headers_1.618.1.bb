SUMMARY = "Microsoft DirectX headers, for Mesa's D3D12 driver on WSL2"
HOMEPAGE = "https://github.com/microsoft/DirectX-Headers"
SECTION = "devel"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=aaa4b40c8c7acbdb03cf0e9103fb0bb1"

# The version Mesa 26.0 pins in subprojects/DirectX-Headers.wrap
SRC_URI = "git://github.com/microsoft/DirectX-Headers.git;protocol=https;nobranch=1"
SRCREV = "64c650b0c6642ab0f3cdf674e38401e02ccd2460"

inherit meson pkgconfig

EXTRA_OEMESON = "-Dbuild-test=false"

# Only headers and static libraries, used when Mesa is built
ALLOW_EMPTY:${PN} = "1"
