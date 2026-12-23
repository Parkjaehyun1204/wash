# 뽀송맵

우리 동네 셀프 빨래방 지도 (Spring Boot, JDK 17, MySQL)

## 처음 시작하기

1. 저장소 받기: `git clone https://github.com/Parkjaehyun1204/wash.git`
2. `src/main/resources/application-example.yaml`을 같은 폴더에 `application.yaml`로 복사하고 값 채우기
   - DB 비밀번호와 네이버 키는 팀장에게 개인 메시지로 받기
   - 자기 PC의 DB를 쓰면 MySQL에서 `CREATE DATABASE wash;`를 한 번 실행
3. `Bootproject1Application` 실행 후 http://localhost:8081 접속

`application.yaml`은 올리지 않습니다. 설정 항목을 추가하면 `application-example.yaml`에도 값 없이 추가해 주세요.

## 작업 순서

`main`에 직접 올리지 않고 브랜치와 PR로 합칩니다.

1. 최신 코드 받기: `git switch main` → `git pull`
2. 내 브랜치 만들기: `git switch -c feature/기능이름`
3. 작업 후 올리기: `git add .` → `git commit -m "무엇을 했는지"` → `git push -u origin HEAD`
4. GitHub에서 **Compare & pull request**를 눌러 PR을 만들고 조원에게 리뷰 요청
5. 조원이 승인하면 **Merge pull request**
6. 모두 1번으로 돌아가 최신 코드 받기

작업 중에 `main`이 바뀌었으면 내 브랜치에서 `git pull origin main`으로 받아 옵니다.

엔티티(테이블)를 바꿀 때는 먼저 팀에 알려 주세요. 서버를 켜면 DB 구조가 바로 바뀝니다.

<!-- 깃허브 커밋/푸시 연습 -->
