<script>
    import { m } from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
    import Field from '#components/Field.svelte';
</script>

<section id="contact" class="nav-safe mb-16">
    <Title index={10}>{m.contactGetInTouch()}</Title>
    <div class="p-4 bg-base-200 rounded-box shadow">
        <span>
            {m.contactAreYouInterestedIn()}
        </span>
        <Field label={m.contactName()} />
        <Field label={m.contactEMail()} />
        <Field multiline label={m.contactMessage()} />
        <button class="btn btn-primary w-full mt-4">{m.contactSend()}</button>
    </div>
</section>
