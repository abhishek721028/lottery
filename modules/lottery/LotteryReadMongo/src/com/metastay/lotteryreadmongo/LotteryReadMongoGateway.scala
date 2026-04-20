
package com.metastay.lotteryreadmongo

import com.mongodb._
import com.mongodb.client.MongoClients
import com.iteration3.smile.mongo.MongoGateway
import com.iteration3.Smile

import scala.concurrent.duration.MILLISECONDS

object LotteryReadMongoGateway extends MongoGateway {

  val conf:com.iteration3.smile.Conf = com.metastay.lotteryreadmongo.LotteryReadMongoObject.conf
  val host: String = conf.getStringMust("host")
  val port: Int = conf.getIntMust("port")
  val dbName: String = conf.getStringMust("dbName")
  val authDbName: String = conf.getString("authDbName").orElse(Smile.conf.getString("mongo.auth.authDbName")).getOrElse(dbName)
  val dbUser: Option[String] = conf.getString("dbUser").orElse(Smile.conf.getString("mongo.auth.dbUser"))
  val password: String = conf.getString("password").orElse(Smile.conf.getString("mongo.auth.password")).orNull

  private val client: com.mongodb.client.MongoClient = {

    val builder = MongoClientSettings.builder()
      .codecRegistry(com.iteration3.smile.mongo.reader.DataConverter.addCodesForSmileMongoTypes(MongoClientSettings.getDefaultCodecRegistry))
      .applyConnectionString(new ConnectionString(s"mongodb://$host:$port"))
      .applyToConnectionPoolSettings(builder => builder.maxSize(50))
      .applyToSocketSettings(builder => {
        builder.connectTimeout(10000, MILLISECONDS)
        builder.readTimeout(60000, MILLISECONDS) // this was earlier socket timeout
      })

    dbUser match {
      case Some(userName) =>
        val credential = MongoCredential.createCredential(userName, authDbName, password.toCharArray)
        MongoClients.create(builder.credential(credential).build())
      case None =>
        MongoClients.create(builder.build())
    }
  }

  val getDb: com.mongodb.client.MongoDatabase = client.getDatabase(dbName)

  def close(): Unit = client.close()
}
     