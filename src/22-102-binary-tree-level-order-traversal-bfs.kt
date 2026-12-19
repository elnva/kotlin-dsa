class Solution {
    fun levelOrder(root: TreeNode?): List<List<Int>> {

        // Henüz işlemediğimiz düğümleri sırayla saklar.
        val queue = ArrayDeque<TreeNode>()

        // Tamamlanan katmanları saklar.
        val output = mutableListOf<List<Int>>()

        // Ağaç boşsa sonuç da boş olmalı.
        if (root == null) return emptyList()

        // İlk katman kök düğümle başlar.
        queue.addLast(root)

        // İşlenecek düğüm kaldığı sürece devam et.
        while (queue.isNotEmpty()) {

            // Bu katmanda kaç düğüm olduğunu kaydet.
            // Çocuklar kuyruğa eklenince sayı değişebilir.
            val levelSize = queue.size

            // Yalnızca bu katmanın değerlerini saklar.
            val levelList = mutableListOf<Int>()

            // Tam olarak bu katmandaki düğüm sayısı kadar dön.
            for (i in 0 until levelSize) {

                // Sıradaki düğümü kuyruktan çıkar.
                val node = queue.removeFirst()

                // Düğümün değerini mevcut katmana ekle.
                levelList.add(node.`val`)

                // Sol çocuk varsa sıranın sonuna ekle.
                val left = node.left
                if (left != null) queue.addLast(left)

                // Sağ çocuk varsa sıranın sonuna ekle.
                val right = node.right
                if (right != null) queue.addLast(right)
            }

            // Katman tamamlandı. Sonuca ekle.
            output.add(levelList)
        }

        // Bütün katmanları döndür.
        return output
    }
}