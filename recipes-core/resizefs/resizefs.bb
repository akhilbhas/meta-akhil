SUMMARY = "Resize data Partition on first boot"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://resize-data.sh \
	   file://resize-data.service"

inherit systemd

S = "${WORKDIR}"

do_install(){
	install -d ${D}${bindir}
	install -m 0755 resize-data.sh ${D}${bindir}

	install -d ${D}${systemd_system_unitdir}
	install -m 0755 resize-data.service ${D}${systemd_system_unitdir}

}

FILES:${PN} += "${bindir}/resize-data.sh"
FILES:${PN} += "${systemd_system_unitdir}/resize-data.service"

SYSTEMD_SERVICE:${PN} = "resize-data.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"
