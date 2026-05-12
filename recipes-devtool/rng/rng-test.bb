SUMMARY = "RNG test application"
DESCRIPTION = "User-space tester for RNG driver"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://github.com/akhilbhas/randomnumberdriver.git;branch=develop;protocol=https"
SRCREV="5912a076135892b65565c1702a72426a379ec4ba"

S = "${WORKDIR}/git"

do_configure[noexec] = "1"

# Build using your test Makefile
do_compile() {
    oe_runmake test \
        CC="${CC}" \
        CFLAGS="${CFLAGS} -I${S}/inc" \
        LDFLAGS="${LDFLAGS}" \
        BIN_DIR=${B}
}

do_install() {
    oe_runmake -C test DESTDIR=${D} install
}
