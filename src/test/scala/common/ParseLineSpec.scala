package edu.luc.etl.osdi.processtree.scala
package common

/** Tests for the `parseLine` method. */
class ParseLineSpec extends munit.FunSuite with IO:

  test("rejects an empty header"):
    intercept[IllegalArgumentException]:
      parseLine("")

  test("rejects a header without PID"):
    intercept[IllegalArgumentException]:
      parseLine("PPID CMD")

  test("rejects a header without PPID"):
    intercept[IllegalArgumentException]:
      parseLine("PID CMD")

  test("rejects a header without CMD"):
    intercept[IllegalArgumentException]:
      parseLine("PPID PID")

  private val simpleHeaderParser = parseLine("PPID PID CMD")

  test("simple header rejects an empty line"):
    intercept[RuntimeException]:
      simpleHeaderParser("")

  test("simple header rejects an invalid line"):
    intercept[RuntimeException]:
      simpleHeaderParser("")

  test("simple header parses a valid line"):
    //             PPID PID CMD
    assert(simpleHeaderParser("1    2   asdf") == (2, 1, "asdf"))

  private val complexHeaderParser = parseLine("i1 PPID i2 PID i3 CMD")

  test("complex header rejects an empty line"):
    intercept[RuntimeException]:
      complexHeaderParser("")

  test("complex header rejects an invalid line"):
    intercept[RuntimeException]:
      complexHeaderParser("")

  test("complex header parses a valid line"):
    //             i1 PPID i2 PID i3 CMD
    assert(complexHeaderParser("i1 1    i2 2   i3 asdf") == (2, 1, "asdf"))

  private val actualHeaderParser = parseLine("  UID   PID  PPID   C STIME   TTY           TIME CMD")

  test("actual header rejects an empty line"):
    intercept[RuntimeException]:
      actualHeaderParser("")

  test("actual header rejects an invalid line"):
    intercept[RuntimeException]:
      actualHeaderParser("    0    17     1   0 0:27.50 /usr/sbin/syslogd")

  test("actual header parses a valid line"):
    assert(
      actualHeaderParser(
        "    0    17     1   0 Thu04PM ??         0:27.50 /usr/sbin/syslogd arg1 arg2"
      ) == (17, 1, "/usr/sbin/syslogd arg1 arg2")
    )

end ParseLineSpec
