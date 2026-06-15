--data.sql (데이터 정의, raw data, insert)

--사용자 초기 mock 데이터
INSERT INTO users (email, nickname) VALUES
('user1@test.com', 'user1'),
('user2@test.com', 'user2'),
('user3@test.com', 'user3');

--게시글 초기 mock 데이터
INSERT INTO posts (user_id, title, content) VALUES
(1, '스프링 스터디 모집', '함께 공부하실 분 모집'),
(1, 'mybatis 아려주실분', '점심살게요'),
(2, 'REST API 고도화 전략', 'HTTP 상태 코드와 에러 응답의 표준을 정합니다');