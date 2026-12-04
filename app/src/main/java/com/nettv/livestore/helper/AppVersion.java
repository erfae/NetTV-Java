package com.nettv.livestore.helper;

public final class AppVersion {
    private AppVersion() {
    }

    public static boolean isNewer(String available, String installed) {
        if (available == null || installed == null) {
            return false;
        }

        String[] availableParts = available.trim().split("\\.", -1);
        String[] installedParts = installed.trim().split("\\.", -1);
        int comparison = 0;
        try {
            int componentCount = Math.max(availableParts.length, installedParts.length);
            for (int i = 0; i < componentCount; i++) {
                int candidate = i < availableParts.length ? readComponent(availableParts[i]) : 0;
                int current = i < installedParts.length ? readComponent(installedParts[i]) : 0;
                if (comparison == 0) {
                    comparison = Integer.compare(candidate, current);
                }
            }
        } catch (NumberFormatException ignored) {
            return false;
        }
        return comparison > 0;
    }

    private static int readComponent(String component) {
        if (!component.matches("[0-9]+")) {
            throw new NumberFormatException();
        }
        return Integer.parseInt(component);
    }
}
