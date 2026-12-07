<script lang="ts">
    import { getLocale, locales, m, setLocale } from '#i18n';
    import { project } from '#lib';
    import Icon from '#icon';
    import { getTheme, setTheme, themes } from '#theme';
    import { routes } from '#routes';

    let lang = $state(getLocale());
    let theme = $state(getTheme());

    $effect(() => {
        if (getLocale() != lang) setLocale(lang);
        if (getTheme() != theme) setTheme(theme);
    });
</script>

<footer class="w-full p-4 pb-12 md:pb-8 flex justify-center">
    <div class="w-full md:w-5xl bg-base-200 rounded-box h-fit flex flex-col shadow-lg shadow-base-300">
        <div class="bg-primary font-bold text-primary-content select-none p-4 rounded-t-box">
            <span class="font-mono text-[6rem] md:text-[12rem]">{project.name}.</span>
        </div>
        <div class="flex flex-col md:flex-row justify-between space-y-8 md:space-y-0 px-8 py-4">
            <div class="flex flex-col space-y-2 text-base-content/70">
                <span class="footer-title">{m.contact()}</span>
                <span>{project.author}</span>
                <a class="footer-link" href="tel:{project.authorPhone}">
                    {m.footerTel({ authorPhone: project.authorPhone })}
                </a>
                <a class="footer-link" href="mailto:{project.authorEmail}">
                    {m.footerMail({ authorEmail: project.authorEmail })}
                </a>
            </div>
            <div class="flex flex-col space-y-2 text-base-content/70">
                <span class="footer-title">{m.pages()}</span>
                <a class="footer-link" href={routes.blog()}>{m.blog()}</a>
                <a class="footer-link" href={routes.projects()}>{m.projects()}</a>
                <a class="footer-link" href={routes.discussion()}>{m.discussion()}</a>
                <a class="footer-link" href={routes.login()}>{m.login()}</a>
            </div>
            <div class="flex flex-col space-y-2 text-base-content/70">
                <span class="footer-title">{m.resources()}</span>
                <a class="footer-link" href={routes.privacy()}>{m.privacyPolicy()}</a>
                <a class="footer-link" href={routes.terms()}>{m.termsOfService()}</a>
                <button class="footer-link" type="button">{m.manageCookies()}</button>
            </div>
            <div
                class="flex flex-row md:pr-0 pr-24 md:space-x-0 space-x-2 md:flex-col space-y-2 justify-center text-base-content/70"
            >
                <label class="select md:w-48">
                    <span class="label"><Icon size={18} name="Languages" /></span>
                    <select bind:value={lang}>
                        {#each Object.values(locales) as locale (locale)}
                            <option value={locale}>{locale}</option>
                        {/each}
                    </select>
                </label>
                <label class="select md:w-48">
                    <span class="label"><Icon size={18} name="Paintbrush" /></span>
                    <select bind:value={theme}>
                        {#each Object.values(themes) as theme (theme)}
                            <option value={theme}>{theme}</option>
                        {/each}
                    </select>
                </label>
            </div>
        </div>
    </div>
</footer>

<style lang="postcss">
    @reference "../ktor-svelte/app.css"

    .footer-title {
        @apply uppercase;
    }

    .footer-link {
    }
</style>
