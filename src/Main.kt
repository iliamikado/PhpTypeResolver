fun inferTypeFromDoc(variable: PhpVariable): PhpType {

    val docBlock = variable.getDocBlock() ?: return TypeFactory.createType("mixed")

    val varTags = docBlock.getTagsByName("var")

    val varName = variable.getName()

    for (tag in varTags) {
        val value = tag.getValue().trim()

        if (value.isEmpty()) continue

        val parts = value.split(" ")

        val typePart = parts[0]
        val tagVarName = if (parts.size > 1) parts[1] else null

        if (tagVarName != null && tagVarName != varName) {
            continue
        }

        val typeNames = typePart.split("|")

        val types = typeNames.map {
            TypeFactory.createType(it.trim())
        }

        return if (types.size == 1) {
            types[0]
        } else {
            TypeFactory.createUnionType(types)
        }
    }

    return TypeFactory.createType("mixed")
}