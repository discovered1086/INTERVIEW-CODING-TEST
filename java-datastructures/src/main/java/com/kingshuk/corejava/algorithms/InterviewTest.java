void main(){
    String [] words = {"spring",
            "java",
            "aws",
            "spring",
            "java",
            "docker",
            "java"};

    System.out.println(checkNumbers(words));
}

private static List<String> checkNumbers(String [] words){
    return Arrays.stream(words)
            .collect(Collectors.groupingBy(word -> word, Collectors.counting()))
            .entrySet()
            .stream()
            .sorted(Map.Entry.<String, Long>comparingByValue()
                    .reversed()
                    .thenComparing(Map.Entry.comparingByKey()))
            .map(Map.Entry::getKey)
            .limit(3)
            .toList();
}
