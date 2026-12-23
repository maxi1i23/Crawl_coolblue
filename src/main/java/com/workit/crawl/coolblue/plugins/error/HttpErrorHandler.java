package com.workit.crawl.coolblue.plugins.error;

import com.workit.crawler.managed.resources.error.Error;
import com.workit.crawler.managed.resources.error.ContentHttpHandler;
import com.workit.crawler.managed.resources.text.ContentResponse;

public final class HttpErrorHandler extends ContentHttpHandler {

    @Override
    public void onResponse(Error<ContentResponse> error) {
    }

    @Override
    public void onException(Error<Exception> error) {
    }
}
