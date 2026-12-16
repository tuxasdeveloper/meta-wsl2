# WSL mounts the Windows GPU libraries (libd3d12, libdxcore) here.
# Mesa's d3d12 driver loads them by name.
case ":${LD_LIBRARY_PATH}:" in
*:/usr/lib/wsl/lib:*) ;;
*) export LD_LIBRARY_PATH="/usr/lib/wsl/lib${LD_LIBRARY_PATH:+:$LD_LIBRARY_PATH}" ;;
esac
