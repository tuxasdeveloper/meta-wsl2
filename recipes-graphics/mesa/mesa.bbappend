# WSL2: render on the Windows GPU through WSLg (Direct3D 12). llvmpipe stays
# as the fallback. Target only: mesa-native stays as it is.
GALLIUMDRIVERS:append:class-target:wsl2 = ",d3d12"
DEPENDS:append:class-target:wsl2 = " directx-headers"
EXTRA_OEMESON:append:class-target:wsl2 = " -Dgallium-d3d12-video=disabled"
