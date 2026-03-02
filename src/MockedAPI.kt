class PhpVariable(private val docBlock: PhpDocBlock?, private val name: String) {
    fun getDocBlock(): PhpDocBlock? {
        return docBlock
    }
    fun getName(): String {
        return name
    }
}

class PhpDocBlock(private val docTags: List<DocTag>) {
    fun getTagsByName(tagName: String): List<DocTag> {
        return docTags.filter { it.name == tagName }
    }
}

class DocTag(val name: String, private val value: String) {
    fun getValue(): String {
        return value
    }
}

open class PhpType(val name: String)

class UnionType(val types: List<PhpType>): PhpType("union")

object TypeFactory {
    fun createType(typeName: String): PhpType {
        return PhpType(typeName)
    }

    fun createUnionType(types: List<PhpType>): UnionType {
        return UnionType(types)
    }
}