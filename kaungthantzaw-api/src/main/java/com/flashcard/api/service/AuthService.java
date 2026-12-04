package com.flashcard.api.service;

import com.flashcard.api.dto.auth.*;
import java.util.*;

public interface AuthService {
    String register(RegisterRequest r);
    String verify(VerifyOtpRequest r);
    String resend(ResendOtpRequest r);
    AuthResponse login(LoginRequest r);
    String forgot(ForgotPasswordRequest r);
    String reset(ResetPasswordRequest r);
}
