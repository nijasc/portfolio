<script>
    import { m } from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
    import Field from '#components/Field.svelte';
</script>

<section id="contact" class="nav-safe">
    <Title index={9}>{m.contactGetInTouch()}</Title>
    <div class="p-4 bg-base-200/40 rounded-box border border-base-300 shadow">
        <span>
            {m.contactAreYouInterestedIn()}
        </span>
        <Field label={m.contactName()} />
        <Field label={m.contactEMail()} />
        <Field multiline label={m.contactMessage()} />
        <button class="btn btn-primary w-full mt-4">{m.contactSend()}</button>
    </div>
</section>
