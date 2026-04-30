#!!/bin/sh

set -e

DEVICE="/dev/mmcblk0"
PART="${DEVICE}p3"

echo "[Resize] Expanding partition ${PART}"

/sbin/parted -s ${DEVICE} resizepart 3 100%

/sbin/partprobe ${DEVICE}

sleep 2

echo "[Resize] Resizing filesystem"

/sbin/resize2fs ${PART}

