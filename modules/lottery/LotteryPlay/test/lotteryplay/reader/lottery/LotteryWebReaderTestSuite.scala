
package lotteryplay.reader.lottery

import org.scalatest._

import lotteryplay.reader.lottery._

import com.iteration3.Smile._
import com.iteration3.smile._
import com.iteration3.smile.kplay.action.ConnectConf
import com.iteration3.smile.kplay.action.SecuredConnectConf

class LotteryWebReaderTestSuite extends FunSuite {

 /*
  implicit lazy val connectConf = ConnectConf("http://localhost:9000", 30000)

  implicit lazy val securedConnectConf = {
    val httpClient = ActionClient.createSessionViaPost("http://localhost:9000/login", Map(), 20000)
    SecuredConnectConf("http://localhost:9000", 30000, httpClient)
  }
  */

  test("test1", Tag("tag1")) {
     // write your tests here ...
     // Action.Input(name = "Ram", age = 19).postTo.println("Resulted in: ") etc etc..

  }
}
     