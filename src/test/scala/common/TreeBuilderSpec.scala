package edu.luc.etl.osdi.processtree.scala
package common

/** Tests for the tree-building algorithm. */
abstract class TreeBuilderSpec(label: String) extends munit.FunSuite with TreeBuilder:

  given CanEqual[ProcessTree, ProcessTree] = CanEqual.derived

  test(s"$label tree builder handles an empty process list"):
    assert(buildTree(Iterator.empty) == TreeFixtures.empty)

  test(s"$label tree builder handles a simple process list"):
    val processes = Iterator((1, 0, "cmd"))
    assert(buildTree(processes) == TreeFixtures.simple)

  test(s"$label tree builder handles a complex process list"):
    val processes = Iterator(
      (1, 0, "cmd1"),
      (2, 1, "cmd2"),
      (3, 1, "cmd3"),
      (4, 3, "cmd4")
    )
    assert(buildTree(processes) == TreeFixtures.complex)

end TreeBuilderSpec
