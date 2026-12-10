package edu.luc.etl.osdi.processtree.scala
package common

import java.io.{BufferedWriter, StringWriter}

/** Tests for the `printTree` method. */
class PrintSpec extends munit.FunSuite with IO:

  private val eol: String = System.lineSeparator().nn

  def swToBw(sw: StringWriter) = new BufferedWriter(sw, IO_BUF_SIZE)

  def fixture() = new StringWriter

  test("a buffered string writer returns the output as a string"):
    val f = fixture()
    val bw = swToBw(f)
    bw.append("asdf")
    bw.flush()
    assert(f.toString == "asdf")

  test("prints an empty tree"):
    val f = fixture()
    given BufferedWriter = swToBw(f)
    printTree(TreeFixtures.empty)
    assert(f.toString == "")

  test("prints a simple tree"):
    val f = fixture()
    given BufferedWriter = swToBw(f)
    printTree(TreeFixtures.simple)
    assert(f.toString == "1: cmd" + eol)

  test("prints a complex tree"):
    val f = fixture()
    given BufferedWriter = swToBw(f)
    printTree(TreeFixtures.complex)
    assert(
      f.toString ==
        """|1: cmd1
         | 2: cmd2
         | 3: cmd3
         |  4: cmd4
         |""".stripMargin
    )

end PrintSpec
