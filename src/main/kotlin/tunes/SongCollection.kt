package tunes

import java.util.NoSuchElementException

class SongCollection {
    private class Song(val name: String, val tune: Tune)

    private class TreeNode(var song: Song, var left: TreeNode? = null, var right: TreeNode? = null)

    private var root: TreeNode? = null

    fun addSong(
        name: String,
        tune: Tune,
    ) {
        root = helper(root, Song(name, tune))
    }

    private fun helper(
        node: TreeNode?,
        newSong: Song,
    ): TreeNode  {
        if (node == null)
            {
                return TreeNode(newSong)
            }

        val comparison = newSong.name.compareTo(node.song.name)
        when {
            comparison < 0 -> node.left = helper(node.left, newSong)
            comparison > 0 -> node.right = helper(node.right, newSong)
            else -> throw UnsupportedOperationException()
        }

        return node
    }

    fun getTune(name: String): Tune {
        return helper2(root, name) ?: throw NoSuchElementException()
    }

    private fun helper2(
        node: TreeNode?,
        name: String,
    ): Tune?  {
        if (node == null)
            {
                return null
            }
        val compare = name.compareTo(node.song.name)
        return when {
            compare < 0 -> helper2(node.left, name)
            compare > 0 -> helper2(node.right, name)
            else -> node.song.tune
        }
//        return node.song.tune
    }

    fun getSongNames(): List<String> {
        val listSongs = mutableListOf<String>()
        traversing(root) { listSongs.add(it.song.name) }
        return listSongs
    }

    private fun traversing( node: TreeNode?, action: (TreeNode) -> Unit) {
        if (node != null){
            traversing(node.left, action)
            action(node)
            traversing(node.right, action)
        }
    }
}

