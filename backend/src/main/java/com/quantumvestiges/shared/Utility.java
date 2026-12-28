package com.quantumvestiges.shared;

import lombok.NonNull;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class Utility {
    public static long getElapsedTime(Date startDate) {
        return (new Date()).getTime() - startDate.getTime();
    }
    public static boolean listContainSharedElement(@NonNull List<String> arr1, @NonNull List<String> arr2) {
        return arr1.stream()
            .anyMatch(arr2::contains);
    }
}