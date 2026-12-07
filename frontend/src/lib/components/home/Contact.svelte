<script>
    import Title from '#lib/components/common/Title.svelte';
    import Field from '#components/Field.svelte';
</script>

<section id="contact" class="nav-safe mb-16">
    <Title index={10}>Get in touch</Title>
    <div class="p-4 bg-base-200 rounded-box shadow">
        <span>
            Are you interested in getting to know me or my profession? Or are you looking for someone that can help you
            with digital solutions. Do not hesitate to contact me.
        </span>
        <Field label="Name" />
        <Field label="E-mail" />
        <Field multiline label="Message" />
        <button class="btn btn-primary w-full mt-4">Send</button>
    </div>
</section>
