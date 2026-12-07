<script>
    import { m } from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
</script>

<section class="w-full flex flex-col nav-safe" id="about-project">
    <Title index={1}>{m.aboutProjectAHandWrittenPortfolio()}</Title>
    <div class="flex flex-col">
        <p>
            {m.aboutProjectInTheModernDay()}
        </p>
        <p>
            {m.aboutProjectAnotherImportantThingFor()}
        </p>
    </div>
</section>
