meta-wsl2
=========

Yocto BSP layer for building an image that runs as a Windows Subsystem for
Linux 2 (WSL2) distro. Based on ericblade/meta-wsl2, ported to Yocto 6.0
(Wrynose).

WSL2 brings its own kernel, so the image is only a root file system
(`*.rootfs.tar.gz`) for `wsl --import`.

Machine
-------

`wsl2`: builds the qemux86-64 packages (MACHINE is reset to qemux86-64, so
unchanged packages are shared with qemux86-64 builds) and adds the `wsl2`
override last, so WSL2 settings win over `qemux86-64` and `qemuall`.

Contents
--------

| Recipe | What it does |
|---|---|
| wsl2-conf | `/etc/wsl.conf` (start systemd, log in as root) and the path to the Windows GPU libraries in `/usr/lib/wsl/lib` |
| mesa | Adds the `d3d12` Gallium driver, which draws on the Windows GPU through WSLg (llvmpipe stays as the fallback) |
| directx-headers | DirectX headers for the `d3d12` driver, at the version Mesa pins |
| wsl2-image.bbclass | Leaves `/etc/resolv.conf` to WSL |

webOS OSE changes for WSL2 are in `meta-webosose/meta-webos-wsl2`.

Build
-----

    bitbake-layers add-layer meta-wsl2
    MACHINE=wsl2 bitbake <image>

Install on Windows
------------------

    wsl --update
    wsl --import <DistroName> C:\WSL\<DistroName> <image>.rootfs.tar.gz
    wsl -d <DistroName>
