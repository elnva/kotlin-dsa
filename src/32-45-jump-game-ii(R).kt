class Solution {
    fun jump(nums: IntArray): Int {

        // Henüz hiç uçuş yapmadık.
        var jumps = 0

        // Mevcut uçuş sayısıyla ulaşabildiğimiz son şehir.
        // Başlangıçta yalnızca Milano'dayız.
        var currentEnd = 0

        // Bir sonraki uçuşla ulaşabileceğimizi
        // keşfettiğimiz en uzak şehir.
        var farthest = 0

        // Şehirlerin bağlantılarını sırayla incele.
        // Son şehrin bağlantılarını incelemeye gerek yok.
        // Çünkü zaten varış noktamız orası.
        for (i in 0 until nums.lastIndex) {

            // Bu şehirden en fazla nereye uçabiliriz?
            val reachable = i + nums[i]

            // Daha önce keşfettiğimiz uzak bir şehri unutma.
            // Yeni keşfettiğimiz daha uzaksa onu kaydet.
            farthest = maxOf(farthest, reachable)

            // Mevcut katmanın son şehrine geldik mi?
            // Örneğin Dubai ve Doha'nın ikisini de inceledik mi?
            if (i == currentEnd) {

                // Artık bir sonraki uçuşa geçiyoruz.
                jumps++

                // Yeni katmanın sınırını belirliyoruz.
                // Örneğin artık Sydney'e kadar ulaşabiliyoruz.
                currentEnd = farthest
            }
        }

        // Hedefe ulaşmak için gereken minimum uçuş sayısı.
        return jumps
    }
}