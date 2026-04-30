FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI += "file://mykernel.cfg"
KERNEL_CONFIG_FRAGMENTS += "mykernel.cfg"
