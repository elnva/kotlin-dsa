class Solution {
    fun removeDuplicates(nums: IntArray): Int {
        // En fazla iki eleman varsa hepsi kalabilir.
        // Bu yüzden hiçbir şeyi değiştirmeden eleman sayısını döndür.
        if (nums.size <= 2) return nums.size

        // İlk iki elemanı kabul ettik.
        // Bundan sonra kabul edeceğimiz sayıyı 2 numaralı konuma yazacağız.
        // write aynı zamanda şu ana kadar kabul ettiğimiz eleman sayısıdır.
        var write = 2

        // İlk iki elemanı zaten kabul ettiğimiz için üçüncüden başla.
        // index, şu anda incelediğimiz sayının konumudur.
        for (index in 2 until nums.size) {

            // nums[index]: Şu anda incelediğimiz sayı.
            // nums[write - 2]: Kabul ettiğimiz kısmın sondan ikinci sayısı.
            //
            // Dizi sıralı olduğu için bu ikisi aynıysa,
            // kabul ettiğimiz son sayı da aynı olmak zorunda.
            // Yeni sayıyı alırsak üçüncü tekrar olur.
            //
            // Farklılarsa yeni sayıyı kabul edebiliriz.
            if (nums[index] != nums[write - 2]) {

                // Kabul ettiğimiz sayıyı sıradaki yazma yerine kopyala.
                // Örneğin write = 2 ise nums[2] konumuna yaz.
                nums[write] = nums[index]

                // Bir sayı daha kabul ettik.
                // Hem kabul edilen eleman sayısını artır,
                // hem de sıradaki yazma yerine geç.
                write++
            }

            // Sayıyı kabul etmediysek hiçbir şey yazmayız.
            // write aynı yerde kalır; döngü sonraki sayıya geçer.
        }

        // Dizinin ilk 'write' elemanı istediğimiz sonucu içeriyor.
        // Geri kalan elemanlar önemli değil.
        // Bu yüzden geçerli kısmın uzunluğunu döndür.
        return write
    }
}