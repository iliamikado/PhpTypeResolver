import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class InferTypeFromDocTest {
    @Test
    fun `standard type`() {
        val variable = PhpVariable(
            PhpDocBlock(listOf(DocTag("var", "User"))),
            $$"$user"
            )
        val type = inferTypeFromDoc(variable)
        assertEquals("User", type.name)
    }

    @Test
    fun `union type`() {
        val variable = PhpVariable(
            PhpDocBlock(listOf(DocTag("var", "string|int"))),
            $$"$id"
        )
        val type = inferTypeFromDoc(variable)
        assertEquals("union", type.name)
        assertTrue(type is UnionType, "union type should be a UnionType")
        assertEquals(listOf("string", "int"), (type as UnionType).types.map { it.name })
    }

    @Test
    fun `named tag`() {
        val variable = PhpVariable(
            PhpDocBlock(listOf(DocTag("var", $$"Logger $log "))),
            $$"$log"
        )
        val type = inferTypeFromDoc(variable)
        assertEquals("Logger", type.name)
    }

    @Test
    fun `name mismatch`() {
        val variable = PhpVariable(
            PhpDocBlock(listOf(DocTag("var", $$" Admin $adm"))),
            $$"$guest"
        )
        val type = inferTypeFromDoc(variable)
        assertEquals("mixed", type.name)
    }

    @Test
    fun `multiple tags`() {
        val variable = PhpVariable(
            PhpDocBlock(listOf(
                DocTag("var", $$"int $id"),
                DocTag("var", $$"string $name")
            )),
            $$"$name"
        )
        val type = inferTypeFromDoc(variable)
        assertEquals("string", type.name)
    }

    @Test
    fun `fallback on docBlock miss`() {
        val variable = PhpVariable(
            null,
            $$"$user"
        )
        val type = inferTypeFromDoc(variable)
        assertEquals("mixed", type.name)
    }

    @Test
    fun `fallback on no matching tag`() {
        val variable = PhpVariable(
            PhpDocBlock(listOf(
                DocTag("var", $$"int $id"),
                DocTag("var", $$"string $name")
            )),
            $$"$user"
        )
        val type = inferTypeFromDoc(variable)
        assertEquals("mixed", type.name)
    }
}