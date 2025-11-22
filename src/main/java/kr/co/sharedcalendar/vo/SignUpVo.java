package kr.co.sharedcalendar.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class SignUpVo {
    private String name;
    private String loginId;
    private String loginPassword;
}
