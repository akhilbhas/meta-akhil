require recipes-core/images/core-image-minimal.bb

DESCRIPTION = "Akhil custom image"
IMAGE_INSTALL:append = " \
  wpa-supplicant \
  bluez5 \
  pi-bluetooth \
  i2c-tools \
"
IMAGE_INSTALL:append = " wifi-service"
IMAGE_INSTALL:append = " kernel-modules linux-firmware-bcm43430"
IMAGE_INSTALL:append = " openssh openssh-sftp-server"
IMAGE_INSTALL:append = " resizefs parted e2fsprogs"

IMAGE_FSTYPES = "wic.bz2"
IMAGE_FSTYPES += "wic"

WKS_FILE = "${TOPDIR}/../meta-raspberrypi/wic/sdimage-raspberrypi.wks"
WKS_FILES = "${TOPDIR}/../meta-raspberrypi/wic/sdimage-raspberrypi.wks"
IMAGE_INSTALL:append = " rng rng-test"