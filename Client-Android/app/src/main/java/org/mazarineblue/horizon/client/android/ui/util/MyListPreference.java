package org.mazarineblue.horizon.client.android.ui.util;

import android.content.*;
import android.content.pm.*;
import androidx.preference.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class MyListPreference {
    private final Context context;
    private final ListPreference preference;

    public static boolean isSystemApplication(ApplicationInfo info) {
        return (info.flags & ApplicationInfo.FLAG_SYSTEM) == 1;
    }

    public MyListPreference(Context context, ListPreference preference) {
        this.context = context;
        this.preference = preference;
    }

    public void clear() {
        preference.setEntries(new CharSequence[0]);
        preference.setEntryValues(new CharSequence[0]);
    }

    public void set(String[] value) {
        if (value != null) {
            preference.setEntries(value);
            preference.setEntryValues(value);
        }
    }

    public void setAppsMatching(Predicate<ApplicationInfo> predicate) {
        set(getAppsMatching(predicate));
    }

    public void setServicesMatching(Intent intent) {
        List<String> list = getPackageNamesMatching(intent);
        set(getAppsWithMatchingServices(info -> list.contains(info.packageName)));
    }

    private List<ApplicationInfo> getAppsMatching(Predicate<ApplicationInfo> predicate) {
        return context.getPackageManager().getInstalledApplications(PackageManager.GET_META_DATA).stream()
                .filter(predicate)
                .sorted(this::compareLabels)
                .collect(Collectors.toList());
    }

    private List<String> getPackageNamesMatching(Intent intent) {
        return context.getPackageManager().queryIntentServices(intent, 0).stream()
                .map(resolveInfo -> resolveInfo.serviceInfo.packageName)
                .collect(Collectors.toList());
    }

    private List<ApplicationInfo> getAppsWithMatchingServices(Predicate<ServiceInfo> predicate) {
        return context.getPackageManager().getInstalledPackages(PackageManager.GET_SERVICES).stream()
                .filter(info -> info.services != null && info.services.length != 0 && Arrays.stream(info.services).anyMatch(predicate))
                .map(info -> info.applicationInfo)
                .sorted(this::compareLabels)
                .collect(Collectors.toList());
    }

    private int compareLabels(PackageItemInfo left, PackageItemInfo right) {
        PackageManager packageManager = context.getPackageManager();
        String l = left.loadLabel(packageManager).toString();
        String r = right.loadLabel(packageManager).toString();
        return l.compareTo(r);
    }

    private void set(List<ApplicationInfo> list) {
        setEntries(list);
        setEntryValues(list);
    }

    private void setEntries(List<ApplicationInfo> list) {
        CharSequence[] entries = list.stream()
                .map(applicationInfo -> applicationInfo.loadLabel(context.getPackageManager()))
                .toArray(CharSequence[]::new);
        preference.setEntries(entries);
    }

    private void setEntryValues(List<ApplicationInfo> list) {
        CharSequence[] entryValues = list.stream()
                .map(applicationInfo -> applicationInfo.packageName)
                .toArray(CharSequence[]::new);
        preference.setEntryValues(entryValues);
    }
}
