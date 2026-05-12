SUMMARY = "Random char device kernel module"
DESCRIPTION = "Custom RNG device driver"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
MODULE_NAME = "rng_custom"
SRC_URI = "git://github.com/akhilbhas/randomnumberdriver.git;branch=develop;protocol=https"
SRCREV="5912a076135892b65565c1702a72426a379ec4ba"

S = "${WORKDIR}/git"

inherit module

# Good practice: tie PV to git
PV = "0.1+git${SRCPV}"
#
KERNEL_MODULE_AUTOLOAD += "rng_custom"
do_compile() {
    oe_runmake -C ${STAGING_KERNEL_DIR} M=${S} modules
}

do_install() {
    install -d ${D}/lib/modules/${KERNEL_VERSION}/extra
    install -m 0644 ${S}/rng_custom.ko ${D}/lib/modules/${KERNEL_VERSION}/extra/
}
