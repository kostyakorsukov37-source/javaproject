public class CacheTest {
    public static void main(String[] args) {
        System.out.println("Cache<Integer>");


        //проверка с Интегером
        Cache<Integer> cache = new Cache<>(3);
    

        cache.add(1);
        cache.add(2);
        cache.add(3);


        cache.add(4);


        //проверка существования
        System.out.println("Элемент 2 существует: " + cache.exists(2));
        System.out.println("Элемент 1 существует: " + cache.exists(1));

        //смотрим первый появившийся элемент
        System.out.println("Первый появившийся элемент: " + cache.getFirst());

        //смотрим последний появившийся элемент
        System.out.println("Последний появившийся элемент: " + cache.getLast());


        //вывод по индексу
        for (int i = 0; i < 3; i++) {
            System.out.println("Элемент по индексу " + i + ": " + cache.getItemByIndex(i));
        }

        //удаление элемента
        System.out.println(cache.remove(2));
        System.out.println("Кэш после удаления 2: " + cache);


        //проверка с Стрингом
        Cache<String> stringCache = new Cache<>(2);

        stringCache.add("Hello");
        stringCache.add("World");
        stringCache.add("Java");

        System.out.println(stringCache);
        System.out.println(stringCache.getFirst());
        System.out.println(stringCache.getLast());
        System.out.println(stringCache.exists("Java"));
        System.out.println(stringCache.exists("Hello"));
    }

}