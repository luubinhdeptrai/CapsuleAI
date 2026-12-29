package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.personalcontext.application.ReviseAppPreferencesService;
import com.capsuleai.personalcontext.application.ViewAppPreferencesService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** The authenticated user's app preferences (units, weather toggle, morning reminder, sizing hints). */
@RestController
@RequestMapping("/api/v1/personal-context/app-preferences")
public class PersonalContextAppPreferencesController {

    private final ViewAppPreferencesService viewAppPreferencesService;
    private final ReviseAppPreferencesService reviseAppPreferencesService;

    public PersonalContextAppPreferencesController(ViewAppPreferencesService viewAppPreferencesService,
                                                   ReviseAppPreferencesService reviseAppPreferencesService) {
        this.viewAppPreferencesService = viewAppPreferencesService;
        this.reviseAppPreferencesService = reviseAppPreferencesService;
    }

    @GetMapping
    public AppPreferencesResponse viewAppPreferences(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return AppPreferencesResponse.from(viewAppPreferencesService.view(owner.accountId()));
    }

    @PatchMapping
    public AppPreferencesResponse reviseAppPreferences(@AuthenticationPrincipal AuthenticatedAccount owner,
                                                       @RequestBody AppPreferencesRevisionRequest request) {
        return AppPreferencesResponse.from(
                reviseAppPreferencesService.revise(request.toCommand(owner.accountId())).profile());
    }
}
