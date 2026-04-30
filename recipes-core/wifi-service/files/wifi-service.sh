#!/bin/sh

IFACE="wlan0"

# Bring interface up
ip link set $IFACE up

# Start wpa_supplicant
wpa_supplicant -B -i $IFACE -c /etc/wpa_supplicant.conf

# Get IP
udhcpc -i $IFACE