# Kafka

## Kafka란?

분산 이벤트 스트리밍 플랫폼  
이벤트 스트리밍이란 소스에서 목적지까지 이벤트를 실시간으로 스트리밍하는 것을 의미  

## 기본 구조
프로듀서,토픽,컨슈머로 이루어짐

Topic = 큐
Topic에 데이터를 삽입할 수 있는 기능을 가진 것이 프로듀서
토픽에 삽입된 데이터를 가져갈 수 있는 것이 컨슈머이다.

### 예제

#### 1. 토픽생성

```shell
docker exec -it kafka kafka-topics.sh --bootstrap-server localhost:9092 --create --topic testTopic
```

#### 2. 프로듀서 실행

```shell
docker exec -it kafka kafka-console-producer.sh --topic testTopic --broker-list 0.0.0.0:9092
```
#### 3. 컨슈머 실행

```shell
docker exec -it kafka kafka-console-consumer.sh --topic testTopic --bootstrap-server localhost:9092
```

실행 후 프로듀서에 내용을 입력하면 컨슈머는 테스트 토픽에 삽입된 데이터를 가져오는 것을 확인할 수 있음

-> 프로듀서를 활용하여 쿠폰을 생성할 유저의 아이디를 토픽에 넣고 컨슈머를 활용하여 유저의 아이디를 가져와서 쿠폰을 생성하도록 구현

---

### 쿠폰 적용

#### Topic 생성
```shell
docker exec -it kafka kafka-topics.sh --bootstrap-server localhost:9092 --create --topic coupon_create
```

#### Consumer 실행
```shell
docker exec -it kafka kafka-console-consumer.sh --topic coupon_create --bootstrap-server localhost:9092 --key-deserializer "org.apache.kafka.common.serialization.StringDeserializer" --value-deserializer "org.apache.kafka.common.serialization.LongDeserializer"
```

---

### 효용

카프카를 사용한다면 API에서 직접 쿠폰을 생성할 때에 비해서 처리량을 조절할 수 있게됨  
따라서 처리량을 조절함으로 데이터베이스 부하량을 줄일 수 있음