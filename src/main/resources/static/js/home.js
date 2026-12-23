

    /* 화면 체험용입니다. 아이디와 비밀번호를 저장하거나 서버에 전송하지 않습니다.
    실제 서비스에서는 아래 세 이벤트를 각각 네이버 OAuth / 로그인 API / 가입 API에 연결하세요. */
    function checkLogin(){
        $.ajax({
            url: "/naver/me",
            type: "GET",
            success: function(data){
                if(data != null && data != "") {
                    $("#naver_nick").text(data.nickname + "님 반갑습니다!"); //실제로 main.html에 들어가주면 좋을 코드
                    $("#naver-login").hide();                //session에 로그인 정보가 확인되면 main.html로 넘기면 좋을듯
                }
            },                                   //=====작동안함 css때문인듯?=====
            error: function(){
                console.log("check login func fail")
            }
        });
    }
    checkLogin();
    const byId = (id) => document.getElementById(id);
    const dialog = byId('notice-dialog');
    function showNotice(title, message, onClose) {
    byId('notice-title').textContent = title;
    byId('notice-message').textContent = message;
    if (onClose) dialog.addEventListener('close', onClose, { once: true });
    dialog.showModal();
}
    function clearErrors(form) {
    form.querySelectorAll('[aria-invalid]').forEach(input => input.removeAttribute('aria-invalid'));
    const error = form.querySelector('.error');
    error.textContent = ''; error.hidden = true;
}
    function showError(form, input, message) {
    const error = form.querySelector('.error');
    error.textContent = message; error.hidden = false;
    input.setAttribute('aria-invalid', 'true'); input.focus();
}
    function changePanel(signup) {
    document.querySelectorAll('form:not([method="dialog"])').forEach(form => {form.reset(); clearErrors(form);});
    document.querySelectorAll('.password-toggle').forEach(button => {
    byId(button.dataset.target).type = 'password'; button.setAttribute('aria-pressed','false'); button.setAttribute('aria-label','비밀번호 표시');
});
    byId('login-panel').hidden = signup;
    byId('signup-panel').hidden = !signup;
    document.title = '뽀송맵 · ' + (signup ? '회원가입' : '로그인');
    byId(signup ? 'signup-title' : 'login-title').focus({preventScroll:true});
}
    byId('open-signup').addEventListener('click', () => changePanel(true));
    // ['back-login', 'return-login'].forEach(id => byId(id).addEventListener('click', () => changePanel(false)));
    byId('brand-home').addEventListener('click', event => {event.preventDefault(); changePanel(false);});
    document.querySelectorAll('.password-toggle').forEach(button => {
    button.addEventListener('click', () => {
        const input = byId(button.dataset.target);
        const visible = input.type === 'password';
        input.type = visible ? 'text' : 'password';
        button.setAttribute('aria-pressed', String(visible));
        button.setAttribute('aria-label', visible ? '비밀번호 숨기기' : '비밀번호 표시');
    });
});

    //네이버로그인

    document.querySelectorAll('.field input').forEach(input => input.addEventListener('input', () => clearErrors(input.form)));
    byId('naver-login').addEventListener('click', () => {
        location.href = "/naver/login";
   // showNotice('네이버 로그인 미리보기', '네이버 로그인 버튼을 선택했어요.\n실제 로그인은 네이버 계정 연동 후 이용할 수 있어요.');
});

    //회원로그인
    byId('login-form').addEventListener('submit', event => {
    event.preventDefault();
    const form = event.currentTarget; clearErrors(form);
    if (!byId('login-id').value.trim()) return showError(form, byId('login-id'), '아이디를 입력해 주세요.');
    if (!byId('login-password').value) return showError(form, byId('login-password'), '비밀번호를 입력해 주세요.');


    const login = {
        email: byId('login-id').value,
        password: byId('login-password').value
    }
        $.ajax({
            url: "/login",
            type: 'POST',
            data: JSON.stringify(login),
            contentType: 'application/json',
            success: function(response) {
                if(response.success === false){
                    showNotice('로그인 실패', response.message || '아이디 또는 비밀번호가 일치하지 않습니다.');
                    return;
                }
                showNotice(
                    '로그인 성공!',
                    '로그인되었습니다.\n내 단골 빨래방을 찾아볼까요?',
                    () => window.location.assign(response.redirect || '/main')
                );

            },
            error: function(xhr, status, error) {
                console.error('Error:', error);
                showNotice('로그인 오류', xhr.responseJSON?.message || '로그인 처리 중 오류가 발생했습니다.');
            }

        })
        // byId('login-password').value = '';




});
    const backBtn = byId('back-login') || document.querySelector('.signup-back');
    if (backBtn) {
        backBtn.addEventListener('click', () => changePanel(false));
    }
    byId('return-login').addEventListener('click', () => changePanel(false));
    byId('return-button').addEventListener('click', () => changePanel(false));



    // 회원가입
    byId('signup-form').addEventListener('submit', event => {
    event.preventDefault();
    const form = event.currentTarget; clearErrors(form);
    const email = byId('signup-id'), nickname = byId('signup-nickname'), password = byId('signup-password'), confirm = byId('signup-confirm');
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.value.trim())) return showError(form, email, '올바른 이메일 주소를 입력해 주세요.');
    if (nickname.value.trim().length < 2) return showError(form, nickname, '닉네임은 2~12자로 입력해 주세요.');
    if (password.value.length < 8) return showError(form, password, '비밀번호는 8자 이상 입력해 주세요.');
    if (password.value !== confirm.value) return showError(form, confirm, '비밀번호가 일치하지 않아요. 다시 확인해 주세요.');

    const user = {
        email: email.value,
        nickname: nickname.value,
        password: password.value
    };
    console.log(user)
    $.ajax({
        url: "/signup",
        type: 'POST',
        data: JSON.stringify(user),
        contentType: 'application/json',
        success: function(response) {
            if (response.success === false) {
                alert(response.message); // "이미 가입된 이메일입니다."
                return;
            }
            showNotice('회원가입 화면 확인 완료', '입력 형식을 확인했어요.\n실제 계정은 생성되지 않지만, 로그인은 시도할 수 있어요!');
            $('#signup-button').off('click').on('click',function (){ window.location.href = response.redirect})
            //alert('등록 성공: ' + JSON.stringify(response));

        },
        error: function(xhr, status, error) {
            console.error('Error:', error);
            alert('등록 중 오류가 발생했습니다.');
        }

    })
        password.value = ''; confirm.value = '';
        // $('#notice-dialog').on('close', function () {
        //     window.location.href = '/';
        // });

    });


    //====================================================================================


    // 일정한 배치의 작은 거품을 그립니다. 외부 이미지나 라이브러리가 필요하지 않습니다.
    const foamGroup = byId('foam-bubbles');
    let seed = 29;
    function random() { seed = (seed * 9301 + 49297) % 233280; return seed / 233280; }
    for (let i = 0; i < 230; i++) {
    const x = random() * 1440;
    const floor = 92 + Math.sin(x / 130) * 23 + Math.sin(x / 55) * 10 + Math.sin(x / 420) * 48;
    const y = floor + random() * 80;
    const circle = document.createElementNS('http://www.w3.org/2000/svg','circle');
    circle.setAttribute('cx', x.toFixed(1)); circle.setAttribute('cy', y.toFixed(1));
    circle.setAttribute('r', (random() * 9 + 2).toFixed(1));
    circle.setAttribute('fill', '#effaff'); circle.setAttribute('fill-opacity', (random() * .28 + .1).toFixed(2));
    circle.setAttribute('class', 'foam-ring'); circle.setAttribute('stroke-opacity', (random() * .5 + .3).toFixed(2));
    foamGroup.appendChild(circle);
}