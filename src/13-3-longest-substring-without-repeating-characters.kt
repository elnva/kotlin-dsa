class Solution {
    fun lengthOfLongestSubstring(s: String): Int {

        // Mevcut pencerenin içindeki benzersiz karakterleri tutar.
        val currentSet = mutableSetOf<Char>()

        // Şimdiye kadar bulduğumuz en uzun
        // tekrarsız substring'in uzunluğunu saklar.
        var longestSubstring = 0

        // Pencerenin string içerisinde başladığı index.
        // Başlangıçta string'in en solundayız.
        var left = 0

        // String içerisindeki karakterleri sırayla dolaş.
        for (char in s) {

            // Yeni karakter zaten pencerenin içinde mi?
            // Eğer öyleyse, doğrudan ekleyemeyiz.
            // Çünkü pencerenin içinde tekrar oluşur.
            while (char in currentSet) {

                // Pencerenin en solundaki karakteri çıkar.
                // Amacımız eski tekrar eden karaktere
                // ulaşana kadar pencereyi küçültmek.
                currentSet.remove(s[left])

                // Soldaki karakteri çıkardığımız için
                // pencerenin başlangıcını bir sağa kaydır.
                left++
            }

            // Buraya ulaştığımızda yeni karakterin
            // artık set içerisinde olmadığından eminiz.
            // Dolayısıyla güvenle pencereye ekleyebiliriz.
            currentSet.add(char)

            // Pencerenin içindeki bütün karakterler benzersiz.
            // Bu yüzden set'in boyutu aynı zamanda
            // mevcut substring'in uzunluğudur.
            //
            // Önceki rekor ile mevcut uzunluğu karşılaştır.
            // Hangisi daha büyükse onu sakla.
            longestSubstring = maxOf(
                longestSubstring,
                currentSet.size
            )
        }

        // Bütün string'i dolaşmayı bitirdik.
        // Bulduğumuz en büyük uzunluğu döndür.
        return longestSubstring
    }
}